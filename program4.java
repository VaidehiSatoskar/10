class Pattern{
        public static void main(String[] args){
                int R=4;
		char ch='A';
                for(int i=1;i<=R;i++){
                        for(int j=1;j<=i;j++){
                                System.out.print(ch+"  ");
				ch++;
                        }
                        System.out.println();
                }
        }
}
